package com.cccis.cccone.views.workFile.areas.parts;

import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import com.cccis.cccone.databinding.PartsFooterLayoutBinding;
import com.cccis.framework.core.android.imaging.ImageLoader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PartsViewHolders.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0002H\u0016R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/parts/PartsFooterViewHolder;", "Lcom/cccis/cccone/views/workFile/areas/parts/PartItemViewHolder;", "Lcom/cccis/cccone/views/workFile/areas/parts/PartsFooterViewModel;", "itemView", "Landroid/view/ViewGroup;", "commandHandler", "Lcom/cccis/cccone/views/workFile/areas/parts/IPartsCommandHandler;", "imageLoader", "Lcom/cccis/framework/core/android/imaging/ImageLoader;", "<init>", "(Landroid/view/ViewGroup;Lcom/cccis/cccone/views/workFile/areas/parts/IPartsCommandHandler;Lcom/cccis/framework/core/android/imaging/ImageLoader;)V", "getCommandHandler", "()Lcom/cccis/cccone/views/workFile/areas/parts/IPartsCommandHandler;", "binding", "Lcom/cccis/cccone/databinding/PartsFooterLayoutBinding;", "getBinding", "()Lcom/cccis/cccone/databinding/PartsFooterLayoutBinding;", "setBinding", "(Lcom/cccis/cccone/databinding/PartsFooterLayoutBinding;)V", "bindViewModel", "", "viewModel", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PartsFooterViewHolder extends PartItemViewHolder<PartsFooterViewModel> {
    public static final int $stable = 8;
    private PartsFooterLayoutBinding binding;
    private final IPartsCommandHandler commandHandler;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PartsFooterViewHolder(ViewGroup itemView, IPartsCommandHandler iPartsCommandHandler, ImageLoader imageLoader) {
        super(itemView, imageLoader);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(imageLoader, "imageLoader");
        this.commandHandler = iPartsCommandHandler;
    }

    public final IPartsCommandHandler getCommandHandler() {
        return this.commandHandler;
    }

    public final PartsFooterLayoutBinding getBinding() {
        return this.binding;
    }

    public final void setBinding(PartsFooterLayoutBinding partsFooterLayoutBinding) {
        this.binding = partsFooterLayoutBinding;
    }

    @Override // com.cccis.framework.ui.util.ViewHolderBase
    public void bindViewModel(PartsFooterViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        ViewGroup rootLayout = getRootLayout();
        if (rootLayout != null) {
            PartsFooterLayoutBinding partsFooterLayoutBinding = (PartsFooterLayoutBinding) DataBindingUtil.bind(rootLayout);
            if (partsFooterLayoutBinding != null) {
                partsFooterLayoutBinding.setViewModel(viewModel);
                partsFooterLayoutBinding.setImageLoader(getImageLoader());
                partsFooterLayoutBinding.setCommandHandler(this.commandHandler);
            } else {
                partsFooterLayoutBinding = null;
            }
            this.binding = partsFooterLayoutBinding;
        }
    }
}
