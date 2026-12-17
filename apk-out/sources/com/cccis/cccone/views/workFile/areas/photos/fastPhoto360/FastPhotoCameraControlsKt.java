package com.cccis.cccone.views.workFile.areas.photos.fastPhoto360;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.cccis.framework.camera.ui.ICameraControlsDelegate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FastPhotoCameraControls.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0004*\u00020\u0005¨\u0006\u0006"}, d2 = {"asFastPhotoCameraControlsDelegate", "Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/IFastPhotoCameraControlsDelegate;", "Lcom/cccis/framework/camera/ui/ICameraControlsDelegate;", "mutateCurrentDrawable", "", "Landroid/widget/ImageView;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class FastPhotoCameraControlsKt {
    public static final IFastPhotoCameraControlsDelegate asFastPhotoCameraControlsDelegate(ICameraControlsDelegate iCameraControlsDelegate) {
        Intrinsics.checkNotNullParameter(iCameraControlsDelegate, "<this>");
        return (IFastPhotoCameraControlsDelegate) iCameraControlsDelegate;
    }

    public static final void mutateCurrentDrawable(ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            imageView.setImageDrawable(drawable.mutate());
        }
    }
}
