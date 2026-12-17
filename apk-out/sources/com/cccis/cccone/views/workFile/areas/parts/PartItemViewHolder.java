package com.cccis.cccone.views.workFile.areas.parts;

import android.view.ViewGroup;
import com.cccis.cccone.R;
import com.cccis.cccone.views.workFile.areas.parts.PartItemLifecycleModel;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.ui.util.ViewHolderBase;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PartsViewHolders.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b'\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0006\u001a\u00020\u0007X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\f\u001a\u0004\u0018\u00010\u0005X\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/parts/PartItemViewHolder;", "T", "Lcom/cccis/cccone/views/workFile/areas/parts/PartItemLifecycleModel;", "Lcom/cccis/framework/ui/util/ViewHolderBase;", "itemView", "Landroid/view/ViewGroup;", "imageLoader", "Lcom/cccis/framework/core/android/imaging/ImageLoader;", "<init>", "(Landroid/view/ViewGroup;Lcom/cccis/framework/core/android/imaging/ImageLoader;)V", "getImageLoader", "()Lcom/cccis/framework/core/android/imaging/ImageLoader;", "rootLayout", "getRootLayout", "()Landroid/view/ViewGroup;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class PartItemViewHolder<T extends PartItemLifecycleModel> extends ViewHolderBase<T> {
    public static final int $stable = 8;
    private final ImageLoader imageLoader;
    private final ViewGroup rootLayout;

    protected final ImageLoader getImageLoader() {
        return this.imageLoader;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PartItemViewHolder(ViewGroup itemView, ImageLoader imageLoader) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(imageLoader, "imageLoader");
        this.imageLoader = imageLoader;
        this.rootLayout = (ViewGroup) itemView.findViewById(R.id.layoutRoot);
    }

    protected final ViewGroup getRootLayout() {
        return this.rootLayout;
    }
}
