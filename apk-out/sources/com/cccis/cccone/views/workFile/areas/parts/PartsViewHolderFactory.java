package com.cccis.cccone.views.workFile.areas.parts;

import android.view.View;
import android.view.ViewGroup;
import com.cccis.framework.core.android.imaging.ImageLoader;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PartsViewHolders.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0010\u0012\f\u0012\n \f*\u0004\u0018\u00010\u00050\u00050\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/parts/PartsViewHolderFactory;", "", "dataTemplateSelector", "Lcom/cccis/cccone/views/workFile/areas/parts/PartsItemsTemplateSelector;", "commandHandler", "Lcom/cccis/cccone/views/workFile/areas/parts/IPartsCommandHandler;", "imageLoader", "Lcom/cccis/framework/core/android/imaging/ImageLoader;", "<init>", "(Lcom/cccis/cccone/views/workFile/areas/parts/PartsItemsTemplateSelector;Lcom/cccis/cccone/views/workFile/areas/parts/IPartsCommandHandler;Lcom/cccis/framework/core/android/imaging/ImageLoader;)V", "weakCommandHandler", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "createInstanceForViewType", "Lcom/cccis/cccone/views/workFile/areas/parts/PartItemViewHolder;", "Lcom/cccis/cccone/views/workFile/areas/parts/PartItemLifecycleModel;", "viewType", "", "parent", "Landroid/view/ViewGroup;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PartsViewHolderFactory {
    public static final int $stable = 8;
    private final PartsItemsTemplateSelector dataTemplateSelector;
    private final ImageLoader imageLoader;
    private final WeakReference<IPartsCommandHandler> weakCommandHandler;

    public PartsViewHolderFactory(PartsItemsTemplateSelector dataTemplateSelector, IPartsCommandHandler commandHandler, ImageLoader imageLoader) {
        Intrinsics.checkNotNullParameter(dataTemplateSelector, "dataTemplateSelector");
        Intrinsics.checkNotNullParameter(commandHandler, "commandHandler");
        Intrinsics.checkNotNullParameter(imageLoader, "imageLoader");
        this.dataTemplateSelector = dataTemplateSelector;
        this.imageLoader = imageLoader;
        this.weakCommandHandler = new WeakReference<>(commandHandler);
    }

    public final PartItemViewHolder<PartItemLifecycleModel> createInstanceForViewType(int viewType, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewForViewType = this.dataTemplateSelector.getViewForViewType(viewType, parent);
        Intrinsics.checkNotNull(viewForViewType, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewForViewType;
        if (viewType == 0) {
            return new PartsHeaderViewHolder(viewGroup, this.imageLoader);
        }
        if (viewType == 1) {
            return new PartsFooterViewHolder(viewGroup, this.weakCommandHandler.get(), this.imageLoader);
        }
        if (viewType == 2) {
            return new PartLineItemViewHolder(viewGroup, this.imageLoader);
        }
        throw new IllegalArgumentException("PartsViewHolderFactory does not support ViewModelType: " + viewType);
    }
}
