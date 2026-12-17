package com.cccis.cccone.views.workFile.areas.parts;

import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import com.cccis.cccone.databinding.PartLineItemLayoutBinding;
import com.cccis.framework.core.android.imaging.ImageLoader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PartsViewHolders.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0002H\u0016R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/parts/PartLineItemViewHolder;", "Lcom/cccis/cccone/views/workFile/areas/parts/PartItemViewHolder;", "Lcom/cccis/cccone/views/workFile/areas/parts/PartLineItemViewModel;", "itemView", "Landroid/view/ViewGroup;", "imageLoader", "Lcom/cccis/framework/core/android/imaging/ImageLoader;", "<init>", "(Landroid/view/ViewGroup;Lcom/cccis/framework/core/android/imaging/ImageLoader;)V", "binding", "Lcom/cccis/cccone/databinding/PartLineItemLayoutBinding;", "getBinding", "()Lcom/cccis/cccone/databinding/PartLineItemLayoutBinding;", "setBinding", "(Lcom/cccis/cccone/databinding/PartLineItemLayoutBinding;)V", "bindViewModel", "", "viewModel", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PartLineItemViewHolder extends PartItemViewHolder<PartLineItemViewModel> {
    public static final int $stable = 8;
    private PartLineItemLayoutBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PartLineItemViewHolder(ViewGroup itemView, ImageLoader imageLoader) {
        super(itemView, imageLoader);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(imageLoader, "imageLoader");
    }

    public final PartLineItemLayoutBinding getBinding() {
        return this.binding;
    }

    public final void setBinding(PartLineItemLayoutBinding partLineItemLayoutBinding) {
        this.binding = partLineItemLayoutBinding;
    }

    @Override // com.cccis.framework.ui.util.ViewHolderBase
    public void bindViewModel(PartLineItemViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        ViewGroup rootLayout = getRootLayout();
        if (rootLayout != null) {
            PartLineItemLayoutBinding partLineItemLayoutBinding = (PartLineItemLayoutBinding) DataBindingUtil.bind(rootLayout);
            if (partLineItemLayoutBinding != null) {
                partLineItemLayoutBinding.setViewModel(viewModel);
                partLineItemLayoutBinding.setImageLoader(getImageLoader());
            } else {
                partLineItemLayoutBinding = null;
            }
            this.binding = partLineItemLayoutBinding;
        }
    }
}
