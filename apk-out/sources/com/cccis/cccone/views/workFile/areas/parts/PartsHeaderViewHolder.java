package com.cccis.cccone.views.workFile.areas.parts;

import android.view.ViewGroup;
import com.cccis.framework.core.android.imaging.ImageLoader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PartsViewHolders.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¨\u0006\f"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/parts/PartsHeaderViewHolder;", "Lcom/cccis/cccone/views/workFile/areas/parts/PartItemViewHolder;", "Lcom/cccis/cccone/views/workFile/areas/parts/PartsHeaderViewModel;", "itemView", "Landroid/view/ViewGroup;", "imageLoader", "Lcom/cccis/framework/core/android/imaging/ImageLoader;", "<init>", "(Landroid/view/ViewGroup;Lcom/cccis/framework/core/android/imaging/ImageLoader;)V", "bindViewModel", "", "viewModel", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PartsHeaderViewHolder extends PartItemViewHolder<PartsHeaderViewModel> {
    public static final int $stable = 8;

    @Override // com.cccis.framework.ui.util.ViewHolderBase
    public void bindViewModel(PartsHeaderViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PartsHeaderViewHolder(ViewGroup itemView, ImageLoader imageLoader) {
        super(itemView, imageLoader);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(imageLoader, "imageLoader");
    }
}
