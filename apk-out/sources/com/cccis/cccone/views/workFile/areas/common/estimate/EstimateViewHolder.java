package com.cccis.cccone.views.workFile.areas.common.estimate;

import android.view.ViewGroup;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.ui.util.ViewHolderBase;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EstimateLineViewHolder.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/common/estimate/EstimateViewHolder;", "TViewModel", "Lcom/cccis/framework/ui/util/ViewHolderBase;", "itemView", "Landroid/view/ViewGroup;", "<init>", "(Landroid/view/ViewGroup;)V", "imageLoader", "Lcom/cccis/framework/core/android/imaging/ImageLoader;", "getImageLoader", "()Lcom/cccis/framework/core/android/imaging/ImageLoader;", "setImageLoader", "(Lcom/cccis/framework/core/android/imaging/ImageLoader;)V", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class EstimateViewHolder<TViewModel> extends ViewHolderBase<TViewModel> {
    public static final int $stable = 8;
    private ImageLoader imageLoader;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EstimateViewHolder(ViewGroup itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    public final ImageLoader getImageLoader() {
        return this.imageLoader;
    }

    public final void setImageLoader(ImageLoader imageLoader) {
        this.imageLoader = imageLoader;
    }
}
