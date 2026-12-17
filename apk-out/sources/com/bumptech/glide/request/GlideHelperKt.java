package com.bumptech.glide.request;

import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.cccis.cccone.app.imaging.CenterOverflowed;
import com.cccis.framework.core.android.imaging.Options;
import com.cccis.framework.core.android.imaging.ScaleType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GlideHelper.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0007¨\u0006\u0005"}, d2 = {"map", "", "Lcom/bumptech/glide/request/RequestOptions;", "options", "Lcom/cccis/framework/core/android/imaging/Options;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class GlideHelperKt {
    public static final void map(RequestOptions requestOptions, Options options) {
        Intrinsics.checkNotNullParameter(requestOptions, "<this>");
        if (options != null) {
            ScaleType scaleType = options.getScaleType();
            if (Intrinsics.areEqual(scaleType, ScaleType.CenterCrop.INSTANCE)) {
                Intrinsics.checkNotNullExpressionValue(requestOptions.centerCrop(), "centerCrop(...)");
            } else if (Intrinsics.areEqual(scaleType, ScaleType.CenterInside.INSTANCE)) {
                Intrinsics.checkNotNullExpressionValue(requestOptions.centerInside(), "centerInside(...)");
            } else if (Intrinsics.areEqual(scaleType, ScaleType.FitCenter.INSTANCE)) {
                Intrinsics.checkNotNullExpressionValue(requestOptions.fitCenter(), "fitCenter(...)");
            } else if (Intrinsics.areEqual(scaleType, ScaleType.CenterOverflowed.INSTANCE)) {
                Intrinsics.checkNotNullExpressionValue(requestOptions.transform(DownsampleStrategy.NONE, new CenterOverflowed()), "transform(...)");
            } else {
                Unit unit = Unit.INSTANCE;
            }
            Integer placeholder = options.getPlaceholder();
            if (placeholder != null) {
                requestOptions.placeholder(placeholder.intValue());
            }
            Integer error = options.getError();
            if (error != null) {
                requestOptions.error(error.intValue());
            }
        }
    }
}
