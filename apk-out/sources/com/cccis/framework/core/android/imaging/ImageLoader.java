package com.cccis.framework.core.android.imaging;

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.cccis.framework.core.android.objectModel.Resource;
import com.google.android.gms.analytics.ecommerce.Promotion;
import kotlin.Metadata;

/* JADX INFO: compiled from: ImageLoader.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J<\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rH&J0\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bH&¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/cccis/framework/core/android/imaging/ImageLoader;", "", "load", "", "resource", "Lcom/cccis/framework/core/android/objectModel/Resource;", Promotion.ACTION_VIEW, "Landroid/widget/ImageView;", "options", "Lcom/cccis/framework/core/android/imaging/Options;", "errorDrawable", "Landroid/graphics/drawable/Drawable;", "progressBar", "Landroid/widget/ProgressBar;", "container", "Landroid/view/ViewGroup;", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ImageLoader {
    void load(Resource resource, ViewGroup container, Options options, Drawable errorDrawable);

    void load(Resource resource, ImageView view, Options options, Drawable errorDrawable, ProgressBar progressBar);

    /* JADX INFO: compiled from: ImageLoader.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ void load$default(ImageLoader imageLoader, Resource resource, ImageView imageView, Options options, Drawable drawable, ProgressBar progressBar, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: load");
        }
        if ((i & 4) != 0) {
            options = null;
        }
        if ((i & 8) != 0) {
            drawable = null;
        }
        if ((i & 16) != 0) {
            progressBar = null;
        }
        imageLoader.load(resource, imageView, options, drawable, progressBar);
    }

    static /* synthetic */ void load$default(ImageLoader imageLoader, Resource resource, ViewGroup viewGroup, Options options, Drawable drawable, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: load");
        }
        if ((i & 4) != 0) {
            options = null;
        }
        if ((i & 8) != 0) {
            drawable = null;
        }
        imageLoader.load(resource, viewGroup, options, drawable);
    }
}
