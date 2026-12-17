package com.cccis.cccone.views.workFile.photoDetail.views;

import android.content.Context;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.cccis.cccone.R;
import com.cccis.cccone.views.workFile.photoDetail.fuel.WorkfilePhotoDetailViewState;
import com.cccis.cccone.views.workFile.photoDetail.viewModel.WorkfilePhotoDetailViewModel;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.tools.AttachmentResourceResolver;
import com.cccis.framework.ui.util.ViewHolderBase;
import com.cccis.framework.ui.widget.TouchImageView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfilePhotoDetailViewHolder.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b'\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u0002*\u000e\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00010\u00042\b\u0012\u0004\u0012\u0002H\u00030\u00052\u00020\u0006B'\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u001e\u001a\u00020\u001fH&J\u000e\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\"R\u0014\u0010\t\u001a\u00020\nX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u000b\u001a\u00020\fX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\r\u001a\u00020\u000eX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001a\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006#"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoDetail/views/WorkfilePhotoDetailViewHolder;", "TState", "Lcom/cccis/cccone/views/workFile/photoDetail/fuel/WorkfilePhotoDetailViewState;", "T", "Lcom/cccis/cccone/views/workFile/photoDetail/viewModel/WorkfilePhotoDetailViewModel;", "Lcom/cccis/framework/ui/util/ViewHolderBase;", "Lcom/cccis/cccone/views/workFile/photoDetail/views/IWorkfilePhotoDetailViewHolder;", "itemView", "Landroid/view/ViewGroup;", "context", "Landroid/content/Context;", "loader", "Lcom/cccis/framework/core/android/imaging/ImageLoader;", "attachmentResolver", "Lcom/cccis/framework/core/android/tools/AttachmentResourceResolver;", "<init>", "(Landroid/view/ViewGroup;Landroid/content/Context;Lcom/cccis/framework/core/android/imaging/ImageLoader;Lcom/cccis/framework/core/android/tools/AttachmentResourceResolver;)V", "getContext", "()Landroid/content/Context;", "getLoader", "()Lcom/cccis/framework/core/android/imaging/ImageLoader;", "getAttachmentResolver", "()Lcom/cccis/framework/core/android/tools/AttachmentResourceResolver;", "photoDetailLayout", "getPhotoDetailLayout", "()Landroid/view/ViewGroup;", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "getLifecycleOwner", "()Landroidx/lifecycle/LifecycleOwner;", "setupBinding", "", "configureImageView", "imageView", "Lcom/cccis/framework/ui/widget/TouchImageView;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class WorkfilePhotoDetailViewHolder<TState extends WorkfilePhotoDetailViewState, T extends WorkfilePhotoDetailViewModel<TState>> extends ViewHolderBase<T> implements IWorkfilePhotoDetailViewHolder {
    public static final int $stable = 8;
    private final AttachmentResourceResolver attachmentResolver;
    private final Context context;
    private final LifecycleOwner lifecycleOwner;
    private final ImageLoader loader;
    private final ViewGroup photoDetailLayout;

    public abstract void setupBinding();

    protected final Context getContext() {
        return this.context;
    }

    protected final ImageLoader getLoader() {
        return this.loader;
    }

    protected final AttachmentResourceResolver getAttachmentResolver() {
        return this.attachmentResolver;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public WorkfilePhotoDetailViewHolder(ViewGroup itemView, Context context, ImageLoader loader, AttachmentResourceResolver attachmentResolver) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(loader, "loader");
        Intrinsics.checkNotNullParameter(attachmentResolver, "attachmentResolver");
        this.context = context;
        this.loader = loader;
        this.attachmentResolver = attachmentResolver;
        this.photoDetailLayout = (ViewGroup) itemView.findViewById(R.id.workfile_photo_detail_layout_root);
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        this.lifecycleOwner = (LifecycleOwner) context;
    }

    public final ViewGroup getPhotoDetailLayout() {
        return this.photoDetailLayout;
    }

    public final LifecycleOwner getLifecycleOwner() {
        return this.lifecycleOwner;
    }

    public final void configureImageView(TouchImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        imageView.resetZoom();
        imageView.setMinZoom(0.5f);
    }
}
