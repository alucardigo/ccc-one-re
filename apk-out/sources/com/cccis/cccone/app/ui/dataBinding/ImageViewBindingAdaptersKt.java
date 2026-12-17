package com.cccis.cccone.app.ui.dataBinding;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.databinding.BindingAdapter;
import com.cccis.cccone.R;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.imaging.Options;
import com.cccis.framework.core.android.objectModel.Resource;
import com.cccis.framework.core.android.tools.AttachmentResourceResolver;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImageViewBindingAdapters.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001aV\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0007\u001a(\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0007¨\u0006\u0014"}, d2 = {"loadImage", "", "Landroid/widget/ImageView;", "imageGuid", "", "imageLoader", "Lcom/cccis/framework/core/android/imaging/ImageLoader;", "attachmentResourceResolver", "Lcom/cccis/framework/core/android/tools/AttachmentResourceResolver;", "isThumbnail", "", "options", "Lcom/cccis/framework/core/android/imaging/Options;", "errorDrawable", "Landroid/graphics/drawable/Drawable;", "progressBar", "Landroid/widget/ProgressBar;", "loader", "resource", "Lcom/cccis/framework/core/android/objectModel/Resource;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class ImageViewBindingAdaptersKt {
    public static /* synthetic */ void loadImage$default(ImageView imageView, String str, ImageLoader imageLoader, AttachmentResourceResolver attachmentResourceResolver, boolean z, Options options, Drawable drawable, ProgressBar progressBar, int i, Object obj) {
        if ((i & 8) != 0) {
            z = false;
        }
        loadImage(imageView, str, imageLoader, attachmentResourceResolver, z, options, (i & 32) != 0 ? null : drawable, (i & 64) != 0 ? null : progressBar);
    }

    @BindingAdapter(requireAll = false, value = {"imageGuid", "imageLoader", "resolver", "isThumbnail", "options", "errorDrawable", "progressBar"})
    public static final void loadImage(ImageView imageView, String str, ImageLoader imageLoader, AttachmentResourceResolver attachmentResourceResolver, boolean z, Options options, Drawable drawable, ProgressBar progressBar) {
        Resource resourceForGuid;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        if (str == null || imageLoader == null || attachmentResourceResolver == null || (resourceForGuid = attachmentResourceResolver.getResourceForGuid(str, z, true)) == null) {
            return;
        }
        imageLoader.load(resourceForGuid, imageView, options, drawable, progressBar);
    }

    @BindingAdapter({"loader", "resource", "options"})
    public static final void loadImage(ImageView imageView, ImageLoader loader, Resource resource, Options options) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        Intrinsics.checkNotNullParameter(loader, "loader");
        if (resource != null) {
            Object tag = imageView.getTag(R.id.imageViewGuidKey);
            String guid = null;
            String str = tag instanceof String ? (String) tag : null;
            if (resource instanceof Resource.Url) {
                guid = ((Resource.Url) resource).getGuid();
            } else if (resource instanceof Resource.Platform.Bitmap) {
                guid = ((Resource.Platform.Bitmap) resource).getGuid();
            }
            if (guid != null) {
                imageView.setTag(R.id.imageViewGuidKey, guid);
            }
            if (guid == null || str == null || !Intrinsics.areEqual(guid, str)) {
                ImageLoader.load$default(loader, resource, imageView, options, null, null, 24, null);
            }
        }
    }
}
