package com.cccis.cccone.views.workFile.photoViewer.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ProgressBar;
import androidx.core.content.ContextCompat;
import androidx.databinding.BindingAdapter;
import com.cccis.cccone.p002domainobjects.AttachmentClassificationType;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.imaging.Options;
import com.cccis.framework.core.android.imaging.ScaleType;
import com.cccis.framework.core.android.objectModel.Resource;
import com.cccis.framework.core.android.tools.AttachmentResourceResolver;
import com.cccis.framework.ui.R;
import com.cccis.framework.ui.widget.TouchImageView;
import com.google.android.material.textfield.TextInputEditText;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PhotoViewerBindingAdapters.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0007\u001a\f\u0010\u0005\u001a\u00020\u0006*\u0004\u0018\u00010\u0004\u001a\u0010\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\r\u001a\u00020\u000e\u001a2\u0010\u0013\u001a\u00020\u0001*\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0007\"\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f\"\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"setInputTypeFromAttachmentType", "", "Lcom/google/android/material/textfield/TextInputEditText;", "classification", "Lcom/cccis/cccone/domainobjects/AttachmentClassificationType;", "toInputType", "", "errorDrawable", "Landroid/graphics/drawable/Drawable;", "getErrorDrawable", "()Landroid/graphics/drawable/Drawable;", "setErrorDrawable", "(Landroid/graphics/drawable/Drawable;)V", "context", "Landroid/content/Context;", "photoImageOptions", "Lcom/cccis/framework/core/android/imaging/Options;", "getPhotoImageOptions", "()Lcom/cccis/framework/core/android/imaging/Options;", "loadImage", "Lcom/cccis/framework/ui/widget/TouchImageView;", "imageGuid", "", "imageLoader", "Lcom/cccis/framework/core/android/imaging/ImageLoader;", "attachmentResourceResolver", "Lcom/cccis/framework/core/android/tools/AttachmentResourceResolver;", "progressBar", "Landroid/widget/ProgressBar;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class PhotoViewerBindingAdaptersKt {
    private static Drawable errorDrawable;
    private static final Options photoImageOptions = new Options(ScaleType.CenterOverflowed.INSTANCE, null, null, 6, null);

    /* JADX INFO: compiled from: PhotoViewerBindingAdapters.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AttachmentClassificationType.values().length];
            try {
                iArr[AttachmentClassificationType.Odometer.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ void setInputTypeFromAttachmentType$default(TextInputEditText textInputEditText, AttachmentClassificationType attachmentClassificationType, int i, Object obj) {
        if ((i & 1) != 0) {
            attachmentClassificationType = null;
        }
        setInputTypeFromAttachmentType(textInputEditText, attachmentClassificationType);
    }

    @BindingAdapter({"attachmentTypeToInputType"})
    public static final void setInputTypeFromAttachmentType(TextInputEditText textInputEditText, AttachmentClassificationType attachmentClassificationType) {
        Intrinsics.checkNotNullParameter(textInputEditText, "<this>");
        textInputEditText.setInputType(toInputType(attachmentClassificationType));
    }

    public static final int toInputType(AttachmentClassificationType attachmentClassificationType) {
        return (attachmentClassificationType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[attachmentClassificationType.ordinal()]) == 1 ? 2 : 8193;
    }

    public static final Drawable getErrorDrawable() {
        return errorDrawable;
    }

    public static final void setErrorDrawable(Drawable drawable) {
        errorDrawable = drawable;
    }

    public static final Drawable getErrorDrawable(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (errorDrawable == null) {
            errorDrawable = ContextCompat.getDrawable(context, R.drawable.camera_error_large);
        }
        return errorDrawable;
    }

    public static final Options getPhotoImageOptions() {
        return photoImageOptions;
    }

    @BindingAdapter({"imageGuid", "imageLoader", "resolver", "progressBar"})
    public static final void loadImage(TouchImageView touchImageView, String str, ImageLoader imageLoader, AttachmentResourceResolver attachmentResourceResolver, ProgressBar progressBar) {
        Resource resourceForGuid;
        Intrinsics.checkNotNullParameter(touchImageView, "<this>");
        Intrinsics.checkNotNullParameter(progressBar, "progressBar");
        if (str == null || imageLoader == null || attachmentResourceResolver == null || (resourceForGuid = attachmentResourceResolver.getResourceForGuid(str, false, true)) == null) {
            return;
        }
        TouchImageView touchImageView2 = touchImageView;
        Options options = photoImageOptions;
        Context context = touchImageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        imageLoader.load(resourceForGuid, touchImageView2, options, getErrorDrawable(context), progressBar);
    }
}
