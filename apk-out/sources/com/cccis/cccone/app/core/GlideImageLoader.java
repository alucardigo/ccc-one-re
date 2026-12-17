package com.cccis.cccone.app.core;

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.core.os.EnvironmentCompat;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.load.model.LazyHeaders;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.GlideHelperKt;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.SimpleTarget;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.request.transition.Transition;
import com.cccis.cccone.app.imaging.GlideApp;
import com.cccis.cccone.app.imaging.GlideRequest;
import com.cccis.cccone.app.imaging.GlideRequests;
import com.cccis.cccone.app.net.interceptors.ApiHeadersInterceptor;
import com.cccis.framework.core.android.imaging.ImageLoader;
import com.cccis.framework.core.android.imaging.Options;
import com.cccis.framework.core.android.objectModel.Resource;
import com.cccis.framework.core.android.tools.ResourceResolver;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.exceptions.AttachmentDownloadException;
import com.cccis.framework.core.common.extensions.View_UtilKt;
import com.cccis.framework.ui.R;
import com.cccis.framework.ui.android.BaseActivity;
import com.google.android.gms.analytics.ecommerce.Promotion;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ImageLoaders.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ6\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J,\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\rH\u0016J\u001a\u0010\u001b\u001a\u00020\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u001c\u0010\u001e\u001a\u00020\u001f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\rH\u0002J\u001e\u0010 \u001a\u0010\u0012\f\u0012\n \"*\u0004\u0018\u00010\r0\r0!2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010#\u001a\n \"*\u0004\u0018\u00010$0$H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/cccis/cccone/app/core/GlideImageLoader;", "Lcom/cccis/framework/core/android/imaging/ImageLoader;", "activity", "Lcom/cccis/framework/ui/android/BaseActivity;", "headers", "Lcom/cccis/cccone/app/net/interceptors/ApiHeadersInterceptor;", "resources", "Lcom/cccis/framework/core/android/tools/ResourceResolver;", "<init>", "(Lcom/cccis/framework/ui/android/BaseActivity;Lcom/cccis/cccone/app/net/interceptors/ApiHeadersInterceptor;Lcom/cccis/framework/core/android/tools/ResourceResolver;)V", "requestManager", "Lcom/cccis/cccone/app/imaging/GlideRequests;", "defaultErrorDrawable", "Landroid/graphics/drawable/Drawable;", "load", "", "resource", "Lcom/cccis/framework/core/android/objectModel/Resource;", Promotion.ACTION_VIEW, "Landroid/widget/ImageView;", "options", "Lcom/cccis/framework/core/android/imaging/Options;", "errorDrawable", "progressBar", "Landroid/widget/ProgressBar;", "container", "Landroid/view/ViewGroup;", "handleBitmapLoadFailure", "glideEx", "Lcom/bumptech/glide/load/engine/GlideException;", "createRequestOptions", "Lcom/bumptech/glide/request/RequestOptions;", "buildLoadRequest", "Lcom/cccis/cccone/app/imaging/GlideRequest;", "kotlin.jvm.PlatformType", "createAuthHeader", "Lcom/bumptech/glide/load/model/LazyHeaders;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class GlideImageLoader implements ImageLoader {
    public static final int $stable = 8;
    private Drawable defaultErrorDrawable;
    private final ApiHeadersInterceptor headers;
    private final GlideRequests requestManager;

    @Inject
    public GlideImageLoader(BaseActivity activity, ApiHeadersInterceptor headers, ResourceResolver resources) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(resources, "resources");
        this.headers = headers;
        GlideRequests glideRequestsWith = GlideApp.with((FragmentActivity) activity);
        Intrinsics.checkNotNullExpressionValue(glideRequestsWith, "with(...)");
        this.requestManager = glideRequestsWith;
        this.defaultErrorDrawable = resources.getDrawable(R.drawable.camera_error);
    }

    @Override // com.cccis.framework.core.android.imaging.ImageLoader
    public void load(final Resource resource, ImageView view, Options options, Drawable errorDrawable, final ProgressBar progressBar) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        Intrinsics.checkNotNullParameter(view, "view");
        buildLoadRequest(resource).listener(new RequestListener<Drawable>() { // from class: com.cccis.cccone.app.core.GlideImageLoader.load.1
            @Override // com.bumptech.glide.request.RequestListener
            public boolean onLoadFailed(GlideException e, Object model, Target<Drawable> target, boolean isFirstResource) {
                ProgressBar progressBar2 = progressBar;
                if (progressBar2 != null) {
                    View_UtilKt.hide(progressBar2);
                }
                this.handleBitmapLoadFailure(e, resource);
                return false;
            }

            @Override // com.bumptech.glide.request.RequestListener
            public boolean onResourceReady(Drawable resource2, Object model, Target<Drawable> target, DataSource dataSource, boolean isFirstResource) {
                ProgressBar progressBar2 = progressBar;
                if (progressBar2 == null) {
                    return false;
                }
                View_UtilKt.hide(progressBar2);
                return false;
            }
        }).apply((BaseRequestOptions<?>) createRequestOptions(options, errorDrawable)).into(view);
    }

    @Override // com.cccis.framework.core.android.imaging.ImageLoader
    public void load(final Resource resource, final ViewGroup container, Options options, Drawable errorDrawable) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        Intrinsics.checkNotNullParameter(container, "container");
        buildLoadRequest(resource).apply((BaseRequestOptions<?>) createRequestOptions(options, errorDrawable)).into(new SimpleTarget<Drawable>() { // from class: com.cccis.cccone.app.core.GlideImageLoader.load.2
            @Override // com.bumptech.glide.request.target.Target
            public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
                onResourceReady((Drawable) obj, (Transition<? super Drawable>) transition);
            }

            @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
            public void onLoadFailed(Drawable errorDrawable2) {
                GlideImageLoader.this.handleBitmapLoadFailure(null, resource);
            }

            public void onResourceReady(Drawable resource2, Transition<? super Drawable> transition) {
                Intrinsics.checkNotNullParameter(resource2, "resource");
                container.setBackground(resource2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleBitmapLoadFailure(GlideException glideEx, Resource resource) {
        String guid;
        String url;
        if (resource instanceof Resource.Platform.Bitmap) {
            guid = ((Resource.Platform.Bitmap) resource).getGuid();
        } else {
            guid = resource instanceof Resource.Url ? ((Resource.Url) resource).getGuid() : EnvironmentCompat.MEDIA_UNKNOWN;
        }
        String str = guid;
        Boolean boolValueOf = null;
        Resource.Url url2 = resource instanceof Resource.Url ? (Resource.Url) resource : null;
        if (url2 != null && (url = url2.getUrl()) != null) {
            boolValueOf = Boolean.valueOf(StringsKt.contains$default((CharSequence) url, (CharSequence) "thumbnail", false, 2, (Object) null));
        }
        String str2 = Intrinsics.areEqual((Object) boolValueOf, (Object) true) ? "failed to download thumbnail" : "failed to download fullsize image";
        Tracer.traceError(glideEx != null ? new AttachmentDownloadException(str2, str, glideEx) : new AttachmentDownloadException(str2, str, null, 4, null), "Failed to load glide image resource", new Object[0]);
    }

    private final RequestOptions createRequestOptions(Options options, Drawable errorDrawable) {
        RequestOptions requestOptions = new RequestOptions();
        GlideHelperKt.map(requestOptions, options);
        if (errorDrawable == null) {
            errorDrawable = this.defaultErrorDrawable;
        }
        RequestOptions requestOptionsError = requestOptions.error(errorDrawable);
        Intrinsics.checkNotNullExpressionValue(requestOptionsError, "error(...)");
        return requestOptionsError;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final GlideRequest<Drawable> buildLoadRequest(Resource resource) {
        GlideRequest<Drawable> glideRequestLoad2;
        if (resource instanceof Resource.Url) {
            String url = ((Resource.Url) resource).getUrl();
            glideRequestLoad2 = this.requestManager.load((Object) (url != null ? new GlideUrl(url, createAuthHeader()) : null));
        } else if (resource instanceof Resource.Platform.Id) {
            glideRequestLoad2 = this.requestManager.load(Integer.valueOf(((Resource.Platform.Id) resource).getId()));
        } else if (resource instanceof Resource.Platform.Drawable) {
            glideRequestLoad2 = this.requestManager.load(((Resource.Platform.Drawable) resource).getDrawable());
        } else {
            if (!(resource instanceof Resource.Platform.Bitmap)) {
                throw new NoWhenBranchMatchedException();
            }
            glideRequestLoad2 = this.requestManager.load(((Resource.Platform.Bitmap) resource).getBitmap());
        }
        Intrinsics.checkNotNull(glideRequestLoad2);
        return glideRequestLoad2;
    }

    private final LazyHeaders createAuthHeader() {
        return new LazyHeaders.Builder().addHeader("Authorization", this.headers.getAuthorizationValue()).build();
    }
}
