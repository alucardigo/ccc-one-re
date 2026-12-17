package com.cccis.framework.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.content.ContextCompat;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.cccis.framework.core.android.tools.ViewUtil;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.async.AsyncProvider;
import com.cccis.framework.ui.widget.CCCFrameLayout;
import com.cccis.framework.ui.widget.CCCImageView;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: CloudImageView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0015\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0005\u0010\tB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\u0005\u0010\fJ\u0010\u0010'\u001a\u00020(2\b\b\u0001\u0010)\u001a\u00020\u000bJ\u0010\u0010*\u001a\u00020(2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eJ\u0010\u0010+\u001a\u00020(2\b\b\u0001\u0010,\u001a\u00020\u000bJ\u0010\u0010-\u001a\u00020(2\b\b\u0001\u0010.\u001a\u00020\u000bJ\u0018\u0010/\u001a\u00020(2\u0010\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u000eJ\u0006\u00100\u001a\u00020(J\u0006\u00101\u001a\u00020(J\u000e\u00102\u001a\u00020(2\u0006\u00103\u001a\u00020\u0019J\u0006\u00104\u001a\u00020(J\u0010\u00105\u001a\u0004\u0018\u00010\u000fH\u0086@¢\u0006\u0002\u00106J\u0010\u00107\u001a\u00020(2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\b\u00108\u001a\u00020(H\u0014J\b\u00109\u001a\u00020(H\u0002J\"\u0010:\u001a\u00020(2\u0006\u0010;\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010<\u001a\u00020(2\u0006\u0010\u0007\u001a\u00020\bH\u0002R\u0018\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u0019@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u000e\u0010\u001c\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001f\u001a\u00020\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0012\u0010 \u001a\u00020\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u001e\u0010!\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u0019@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001bR\u000e\u0010\"\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006="}, d2 = {"Lcom/cccis/framework/ui/CloudImageView;", "Lcom/cccis/framework/ui/widget/CCCFrameLayout;", "Lcom/cccis/framework/ui/widget/CCCImageView$Listener;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "imageProvider", "Lcom/cccis/framework/core/common/async/AsyncProvider;", "Landroid/graphics/Bitmap;", "value", "Lcom/cccis/framework/ui/widget/CCCImageView;", "imageView", "getImageView", "()Lcom/cccis/framework/ui/widget/CCCImageView;", "progressBar", "Landroid/widget/ProgressBar;", "content", "Landroid/widget/FrameLayout;", "", "isDownloading", "()Z", "isCancelled", "errorIconDrawable", "Landroid/graphics/drawable/Drawable;", "errorIconDrawableRes", "errorBackgroundRes", "isEmpty", "isDrawableDisposed", "placeholderViewStub", "Landroid/view/ViewStub;", "placeholderView", "Landroid/view/View;", "setContentBackgroundColor", "", TypedValues.Custom.S_COLOR, "setErrorIconDrawable", "setErrorIconDrawableRes", "drawableRes", "setErrorBackgroundColorRes", "colorRes", "setImageProvider", "setIsEmpty", "resetImage", "setAdjustViewBounds", "adjustViewBounds", "cancelDownload", "beginDownloadAsync", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onBitmapRecycled", "onDispose", "disposeDrawables", "init", "ctx", "applyAttributes", "FrameworkUI"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CloudImageView extends CCCFrameLayout implements CCCImageView.Listener {
    private FrameLayout content;
    private int errorBackgroundRes;
    private Drawable errorIconDrawable;
    private int errorIconDrawableRes;
    private AsyncProvider<Bitmap> imageProvider;
    private CCCImageView imageView;
    private volatile boolean isCancelled;
    private boolean isDownloading;
    private boolean isDrawableDisposed;
    private boolean isEmpty;
    private View placeholderView;
    private ViewStub placeholderViewStub;
    private ProgressBar progressBar;

    public final CCCImageView getImageView() {
        return this.imageView;
    }

    /* JADX INFO: renamed from: isDownloading, reason: from getter */
    public final boolean getIsDownloading() {
        return this.isDownloading;
    }

    /* JADX INFO: renamed from: isEmpty, reason: from getter */
    public final boolean getIsEmpty() {
        return this.isEmpty;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloudImageView(Context context) {
        super(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
        init(context, null, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloudImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
        init(context, attributeSet, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloudImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        init(context, attributeSet, i);
    }

    public final void setContentBackgroundColor(int color) {
        FrameLayout frameLayout = this.content;
        Intrinsics.checkNotNull(frameLayout);
        frameLayout.setBackgroundColor(color);
    }

    public final void setErrorIconDrawable(Drawable errorIconDrawable) {
        this.errorIconDrawable = errorIconDrawable;
    }

    public final void setErrorIconDrawableRes(int drawableRes) {
        this.errorIconDrawableRes = drawableRes;
    }

    public final void setErrorBackgroundColorRes(int colorRes) {
        this.errorBackgroundRes = colorRes;
    }

    public final void setImageProvider(AsyncProvider<Bitmap> imageProvider) {
        this.imageProvider = imageProvider;
    }

    public final void setIsEmpty() {
        this.isEmpty = true;
    }

    public final void resetImage() {
        View view = this.placeholderView;
        if (view != null) {
            Intrinsics.checkNotNull(view);
            view.setVisibility(0);
        }
        CCCImageView cCCImageView = this.imageView;
        Intrinsics.checkNotNull(cCCImageView);
        cCCImageView.setVisibility(8);
        CCCImageView cCCImageView2 = this.imageView;
        Intrinsics.checkNotNull(cCCImageView2);
        cCCImageView2.setImageBitmap(null);
        CCCImageView cCCImageView3 = this.imageView;
        Intrinsics.checkNotNull(cCCImageView3);
        cCCImageView3.setImageDrawable(null);
        ProgressBar progressBar = this.progressBar;
        Intrinsics.checkNotNull(progressBar);
        progressBar.setVisibility(8);
        this.isEmpty = false;
    }

    public final void setAdjustViewBounds(boolean adjustViewBounds) {
        CCCImageView cCCImageView = this.imageView;
        Intrinsics.checkNotNull(cCCImageView);
        cCCImageView.setAdjustViewBounds(adjustViewBounds);
    }

    public final void cancelDownload() {
        this.isCancelled = true;
        CCCImageView cCCImageView = this.imageView;
        if (cCCImageView != null) {
            Intrinsics.checkNotNull(cCCImageView);
            cCCImageView.setImageBitmap(null);
        }
        ProgressBar progressBar = this.progressBar;
        if (progressBar != null) {
            Intrinsics.checkNotNull(progressBar);
            progressBar.setVisibility(8);
        }
        AsyncProvider<Bitmap> asyncProvider = this.imageProvider;
        if (asyncProvider != null) {
            Intrinsics.checkNotNull(asyncProvider);
            asyncProvider.cancelDownload();
        }
    }

    /* JADX INFO: renamed from: com.cccis.framework.ui.CloudImageView$beginDownloadAsync$2, reason: invalid class name */
    /* JADX INFO: compiled from: CloudImageView.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Landroid/graphics/Bitmap;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.framework.ui.CloudImageView$beginDownloadAsync$2", f = "CloudImageView.kt", i = {}, l = {134}, m = "invokeSuspend", n = {}, nl = {136}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Bitmap>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CloudImageView.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Bitmap> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (CloudImageView.this.imageProvider == null) {
                        return null;
                    }
                    CloudImageView.this.isDownloading = true;
                    CloudImageView.this.isCancelled = false;
                    ProgressBar progressBar = CloudImageView.this.progressBar;
                    Intrinsics.checkNotNull(progressBar);
                    progressBar.setIndeterminate(true);
                    if (CloudImageView.this.placeholderView != null) {
                        View view = CloudImageView.this.placeholderView;
                        Intrinsics.checkNotNull(view);
                        view.setVisibility(8);
                    }
                    ProgressBar progressBar2 = CloudImageView.this.progressBar;
                    Intrinsics.checkNotNull(progressBar2);
                    progressBar2.setVisibility(0);
                    AsyncProvider asyncProvider = CloudImageView.this.imageProvider;
                    Intrinsics.checkNotNull(asyncProvider);
                    this.label = 1;
                    obj = asyncProvider.getAsync(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Bitmap bitmap = (Bitmap) obj;
                if (!CloudImageView.this.isCancelled) {
                    if (CloudImageView.this.isDrawableDisposed) {
                        Tracer.traceInfo("CloudImageView::onSuccess but drawables are disposed.", new Object[0]);
                        return null;
                    }
                    if (CloudImageView.this.getIsEmpty()) {
                        CloudImageView.this.resetImage();
                        return bitmap;
                    }
                    if (bitmap != null) {
                        CCCImageView imageView = CloudImageView.this.getImageView();
                        Intrinsics.checkNotNull(imageView);
                        imageView.setImageBitmap(bitmap);
                        CCCImageView imageView2 = CloudImageView.this.getImageView();
                        Intrinsics.checkNotNull(imageView2);
                        imageView2.setVisibility(0);
                        ProgressBar progressBar3 = CloudImageView.this.progressBar;
                        Intrinsics.checkNotNull(progressBar3);
                        progressBar3.setVisibility(8);
                        CloudImageView.this.isDownloading = false;
                        ProgressBar progressBar4 = CloudImageView.this.progressBar;
                        Intrinsics.checkNotNull(progressBar4);
                        progressBar4.setIndeterminate(false);
                        if (CloudImageView.this.placeholderView != null) {
                            View view2 = CloudImageView.this.placeholderView;
                            Intrinsics.checkNotNull(view2);
                            view2.setVisibility(8);
                        }
                    }
                    return bitmap;
                }
                Tracer.traceInfo("CloudImageView::onSuccess but was canceled.", new Object[0]);
                return null;
            } catch (CancellationException unused) {
                Tracer.traceWarning("CloudImageView download image was cancelled", new Object[0]);
                return null;
            } catch (Exception e) {
                if (!CloudImageView.this.isCancelled) {
                    if (CloudImageView.this.isDrawableDisposed) {
                        Tracer.traceInfo("CloudImageView::onFailure but drawables are disposed.", new Object[0]);
                        return null;
                    }
                    CCCImageView imageView3 = CloudImageView.this.getImageView();
                    Intrinsics.checkNotNull(imageView3);
                    imageView3.setImageBitmap(null);
                    CCCImageView imageView4 = CloudImageView.this.getImageView();
                    Intrinsics.checkNotNull(imageView4);
                    imageView4.setVisibility(0);
                    ProgressBar progressBar5 = CloudImageView.this.progressBar;
                    Intrinsics.checkNotNull(progressBar5);
                    progressBar5.setVisibility(8);
                    CloudImageView.this.isDownloading = false;
                    ProgressBar progressBar6 = CloudImageView.this.progressBar;
                    Intrinsics.checkNotNull(progressBar6);
                    progressBar6.setIndeterminate(false);
                    if (CloudImageView.this.placeholderView != null) {
                        View view3 = CloudImageView.this.placeholderView;
                        Intrinsics.checkNotNull(view3);
                        view3.setVisibility(8);
                    }
                    boolean isEmpty = CloudImageView.this.getIsEmpty();
                    CloudImageView cloudImageView = CloudImageView.this;
                    if (!isEmpty) {
                        Drawable drawable = cloudImageView.errorIconDrawable;
                        CloudImageView cloudImageView2 = CloudImageView.this;
                        if (drawable == null) {
                            int i2 = cloudImageView2.errorIconDrawableRes;
                            CloudImageView cloudImageView3 = CloudImageView.this;
                            if (i2 == 0) {
                                if (cloudImageView3.placeholderView != null) {
                                    View view4 = CloudImageView.this.placeholderView;
                                    Intrinsics.checkNotNull(view4);
                                    view4.setVisibility(0);
                                }
                            } else {
                                CCCImageView imageView5 = cloudImageView3.getImageView();
                                Intrinsics.checkNotNull(imageView5);
                                imageView5.setImageDrawable(ContextCompat.getDrawable(CloudImageView.this.getContext(), CloudImageView.this.errorIconDrawableRes));
                                FrameLayout frameLayout = CloudImageView.this.content;
                                Intrinsics.checkNotNull(frameLayout);
                                frameLayout.setBackgroundResource(CloudImageView.this.errorBackgroundRes);
                            }
                        } else {
                            CCCImageView imageView6 = cloudImageView2.getImageView();
                            Intrinsics.checkNotNull(imageView6);
                            imageView6.setImageDrawable(CloudImageView.this.errorIconDrawable);
                        }
                    } else {
                        cloudImageView.resetImage();
                    }
                    Tracer.traceError(e, "attachment thumbnail download failed", new Object[0]);
                    AsyncProvider asyncProvider2 = CloudImageView.this.imageProvider;
                    Intrinsics.checkNotNull(asyncProvider2);
                    asyncProvider2.cancelDownload();
                    throw e;
                }
                Tracer.traceInfo("CloudImageView::onFailure but was canceled.", new Object[0]);
                return null;
            }
        }
    }

    public final Object beginDownloadAsync(Continuation<? super Bitmap> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass2(null), continuation);
    }

    @Override // com.cccis.framework.ui.widget.CCCImageView.Listener
    public void onBitmapRecycled(CCCImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Tracer.traceWarning("Bitmap was recycled while this view was still using it, we need to re-download the image...", new Object[0]);
        if (!isAttachedToWindow() || getParent() == null || getIsDisposed()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getUiThreadScope(), null, null, new AnonymousClass1(null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.framework.ui.CloudImageView$onBitmapRecycled$1, reason: invalid class name */
    /* JADX INFO: compiled from: CloudImageView.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.framework.ui.CloudImageView$onBitmapRecycled$1", f = "CloudImageView.kt", i = {}, l = {213}, m = "invokeSuspend", n = {}, nl = {214}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CloudImageView.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    if (CloudImageView.this.beginDownloadAsync(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (Exception e) {
                Tracer.traceError(e, "Failed to re-download recycled bitmap", new Object[0]);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.cccis.framework.ui.widget.CCCFrameLayout
    protected void onDispose() {
        disposeDrawables();
        super.onDispose();
    }

    private final void disposeDrawables() {
        CCCImageView cCCImageView = this.imageView;
        if (cCCImageView != null) {
            Intrinsics.checkNotNull(cCCImageView);
            cCCImageView.setListener(null);
            CCCImageView cCCImageView2 = this.imageView;
            Intrinsics.checkNotNull(cCCImageView2);
            cCCImageView2.setImageDrawable(null);
            removeView(this.imageView);
            this.imageView = null;
        }
        this.isDrawableDisposed = true;
        Tracer.traceInfo("CloudImageView::disposeDrawables", new Object[0]);
    }

    private final void init(Context ctx, AttributeSet attrs, int defStyleAttr) {
        CloudImageView cloudImageView = this;
        LayoutInflater.from(ctx).inflate(R.layout.cloud_image_view, cloudImageView);
        this.imageView = (CCCImageView) ViewUtil.findViewById(cloudImageView, R.id.imageView);
        this.progressBar = (ProgressBar) ViewUtil.findViewById(cloudImageView, R.id.progressBar);
        this.placeholderViewStub = (ViewStub) ViewUtil.findViewById(cloudImageView, R.id.viewStub);
        this.content = (FrameLayout) ViewUtil.findViewById(cloudImageView, R.id.cloudImageViewContent);
        CCCImageView cCCImageView = this.imageView;
        Intrinsics.checkNotNull(cCCImageView);
        cCCImageView.setListener(this);
        if (attrs != null) {
            applyAttributes(attrs);
        }
        resetImage();
    }

    private final void applyAttributes(AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attrs, R.styleable.CloudImageView, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            try {
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.CloudImageView_placeholderViewLayoutResource, 0);
                if (resourceId != 0) {
                    ViewStub viewStub = this.placeholderViewStub;
                    Intrinsics.checkNotNull(viewStub);
                    viewStub.setLayoutResource(resourceId);
                }
                ViewStub viewStub2 = this.placeholderViewStub;
                Intrinsics.checkNotNull(viewStub2);
                if (viewStub2.getLayoutResource() != 0) {
                    ViewStub viewStub3 = this.placeholderViewStub;
                    Intrinsics.checkNotNull(viewStub3);
                    this.placeholderView = viewStub3.inflate();
                }
            } catch (Exception e) {
                Tracer.traceError(e, "CloudImageView::applyAttributes", new Object[0]);
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
            this.placeholderViewStub = null;
        }
    }
}
